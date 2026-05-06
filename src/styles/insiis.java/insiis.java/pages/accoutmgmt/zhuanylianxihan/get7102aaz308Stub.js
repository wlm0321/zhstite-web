//ODA Generated JavaScript Stub for ZhuanylLianxihuanVS.java.get7102aaz308
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="get7102aaz308Stub.js"></script>
function get7102aaz308(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/zhuanylianxihan/Get7102aaz308Action.do?method=get7102aaz308',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

