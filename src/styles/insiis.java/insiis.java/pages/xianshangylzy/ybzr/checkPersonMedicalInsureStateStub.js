//ODA Generated JavaScript Stub for ylydzrShVS.java.checkPersonMedicalInsureState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonMedicalInsureStateStub.js"></script>
function checkPersonMedicalInsureState(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/ybzr/CheckPersonMedicalInsureStateAction.do?method=checkPersonMedicalInsureState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

