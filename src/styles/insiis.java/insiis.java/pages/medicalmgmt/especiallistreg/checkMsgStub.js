//ODA Generated JavaScript Stub for EspecialListRegVS.java.checkMsg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkMsgStub.js"></script>
function checkMsg(elrdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.elrdto = elrdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especiallistreg/CheckMsgAction.do?method=checkMsg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

