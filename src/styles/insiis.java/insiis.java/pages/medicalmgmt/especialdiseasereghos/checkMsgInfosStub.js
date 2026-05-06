//ODA Generated JavaScript Stub for EspecialDiseaseRegVS.java.checkMsgInfos
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkMsgInfosStub.js"></script>
function checkMsgInfos(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasereghos/CheckMsgInfosAction.do?method=checkMsgInfos',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

