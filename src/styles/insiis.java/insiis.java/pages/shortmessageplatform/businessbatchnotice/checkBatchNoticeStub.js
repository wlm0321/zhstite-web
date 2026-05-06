//ODA Generated JavaScript Stub for BusinessBatchNoticeVS.java.checkBatchNotice
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkBatchNoticeStub.js"></script>
function checkBatchNotice(ac01Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ac01Data = ac01Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/shortmessageplatform/businessbatchnotice/CheckBatchNoticeAction.do?method=checkBatchNotice',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

