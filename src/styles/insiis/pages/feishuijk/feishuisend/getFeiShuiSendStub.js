//ODA Generated JavaScript Stub for FeiShuiResultVS.java.getFeiShuiSend
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFeiShuiSendStub.js"></script>
function getFeiShuiSend(YWDH,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.YWDH = YWDH;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/feishuijk/GetFeiShuiSendAction.do?method=getFeiShuiSend',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

