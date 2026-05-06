//ODA Generated JavaScript Stub for FundCollectAlterVS.java.getAae140KeyAndValue
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae140KeyAndValueStub.js"></script>
function getAae140KeyAndValue(aac0011,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac0011;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/fundcollectalter/GetAae140KeyAndValueAction.do?method=getAae140KeyAndValue',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

