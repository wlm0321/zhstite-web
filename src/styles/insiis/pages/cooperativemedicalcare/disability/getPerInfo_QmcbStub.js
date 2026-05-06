//ODA Generated JavaScript Stub for DisabilityRegisterVS.java.getPerInfo_Qmcb
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPerInfo_QmcbStub.js"></script>
function getPerInfo_Qmcb(aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/disbility/GetPerInfo_QmcbAction.do?method=getPerInfo_Qmcb',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

