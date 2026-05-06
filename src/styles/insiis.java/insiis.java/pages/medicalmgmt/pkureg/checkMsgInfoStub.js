//ODA Generated JavaScript Stub for EspecialDiseaseRegVS.java.checkMsgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkMsgInfoStub.js"></script>
function checkMsgInfo(aac001,flag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.flag = flag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasereghos/CheckMsgInfoAction.do?method=checkMsgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

