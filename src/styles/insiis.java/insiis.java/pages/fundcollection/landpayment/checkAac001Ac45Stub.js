//ODA Generated JavaScript Stub for LandPayMentVS.java.checkAac001Ac45
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAac001Ac45Stub.js"></script>
function checkAac001Ac45(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/landpayment/CheckAac001Ac45Action.do?method=checkAac001Ac45',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

