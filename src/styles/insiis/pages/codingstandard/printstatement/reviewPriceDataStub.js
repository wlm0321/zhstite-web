//ODA Generated JavaScript Stub for PrintStatementVS.java.reviewPriceData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="reviewPriceDataStub.js"></script>
function reviewPriceData(priceId,request,response,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.priceId = priceId;
  ODA_TRANSMIT_OBJECT.request = request;
  ODA_TRANSMIT_OBJECT.response = response;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/codingstandard/printstatement/ReviewPriceDataAction.do?method=reviewPriceData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

