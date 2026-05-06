//ODA Generated JavaScript Stub for FeiShuiResultVS.java.getFeiShuiDanwei
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFeiShuiDanweiStub.js"></script>
function getFeiShuiDanwei(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/feishuijk/GetFeiShuiDanweiAction.do?method=getFeiShuiDanwei',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

