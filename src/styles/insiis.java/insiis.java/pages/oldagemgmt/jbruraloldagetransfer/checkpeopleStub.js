//ODA Generated JavaScript Stub for jbRuralOldageTransferVS.java.checkpeople
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkpeopleStub.js"></script>
function checkpeople(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbruraloldagetransfer/CheckpeopleAction.do?method=checkpeople',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

