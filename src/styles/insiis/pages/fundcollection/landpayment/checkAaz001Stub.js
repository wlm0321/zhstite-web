//ODA Generated JavaScript Stub for LandPayMentVS.java.checkAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAaz001Stub.js"></script>
function checkAaz001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/landpayment/CheckAaz001Action.do?method=checkAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

