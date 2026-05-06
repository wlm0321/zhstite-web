//ODA Generated JavaScript Stub for RelativeNursingRecoveryVS.java.checkdy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkdyStub.js"></script>
function checkdy(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/relativeNursingRecovery/CheckdyAction.do?method=checkdy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

