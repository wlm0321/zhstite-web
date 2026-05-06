//ODA Generated JavaScript Stub for Stop221SixMonthsVS.java.nostopSave
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="nostopSaveStub.js"></script>
function nostopSave(nostopInfo,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.nostopInfo = nostopInfo;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/stop221sixmonths/NostopSaveAction.do?method=nostopSave',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

