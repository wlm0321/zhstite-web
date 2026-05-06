//ODA Generated JavaScript Stub for LandIncomeMentVS.java.checkAac001Ac38
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAac001Ac38Stub.js"></script>
function checkAac001Ac38(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/landpayment/CheckAac001Ac38Action.do?method=checkAac001Ac38',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

