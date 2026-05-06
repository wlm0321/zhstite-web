//ODA Generated JavaScript Stub for EnterbenefitConfirmVS.java.getPerInfo_Qmcb
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPerInfo_QmcbStub.js"></script>
function getPerInfo_Qmcb(aae135,param1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterbenefitconfirm/GetPerInfo_QmcbAction.do?method=getPerInfo_Qmcb',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

