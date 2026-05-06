//ODA Generated JavaScript Stub for RelativeNursingRecoveryVS.java.getdy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getdyStub.js"></script>
function getdy(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/relativeNursingRecovery/GetdyAction.do?method=getdy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

