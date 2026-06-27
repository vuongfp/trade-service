#$auth = Invoke-RestMethod -Uri http://localhost:8080/api/auth/login -Method Post -ContentType "application/json" -Body (@{username="trader1"; password="trader-pass"} | ConvertTo-Json)
#$auth.token
#$headers = @{ Authorization = "Bearer $($auth.token)" }
#Invoke-RestMethod -Uri http://localhost:8080/api/trades -Method Get -Headers $headers
#
#Invoke-RestMethod -Uri http://localhost:8080/api/trades -Method Post -ContentType "application/json" -Headers $headers -Body (@{symbol="AAPL"; side="BUY"; quantity=100; price=192.55; counterparty="GOLDMAN"} | ConvertTo-Json)
#
#try {
#    Invoke-RestMethod -Uri http://localhost:8080/api/fix/trade -Method Post -ContentType "text/plain" -Headers $headers -Body "8=FIX.4.4|35=D|55=AAPL|54=1|38=100|44=192.55|49=GOLDMAN"
#} catch {
#    $_.Exception.Response.StatusCode
#}

$oms = Invoke-RestMethod -Uri http://localhost:8080/api/auth/login -Method Post -ContentType "application/json" -Body (@{username="oms-system"; password="oms-pass"} | ConvertTo-Json)
$omsHeaders = @{ Authorization = "Bearer $($oms.token)" }

Invoke-RestMethod -Uri http://localhost:8080/api/fix/trade -Method Post -ContentType "text/plain" -Headers $omsHeaders -Body "8=FIX.4.4|35=D|55=TSLA|54=2|38=50|44=250.00|49=MORGAN"