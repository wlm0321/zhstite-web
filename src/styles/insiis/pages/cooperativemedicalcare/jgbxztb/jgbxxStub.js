//ODA Generated JavaScript Stub for JgbxztbVS.java.jgbxx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="jgbxxStub.js"></script>
function jgbxx(aac147,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac147 = aac147;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/jgbxztb/JgbxxAction.do?method=jgbxx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

