//ODA Generated JavaScript Stub for FeiShuiResultVS.java.getDataDictionary
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDataDictionaryStub.js"></script>
function getDataDictionary(YWDH,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.YWDH = YWDH;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/feishuijk/GetDataDictionaryAction.do?method=getDataDictionary',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

