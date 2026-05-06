//ODA Generated JavaScript Stub for JgbrenyuantbVS.java.getList
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getListStub.js"></script>
function getList(aab030,aab069,aac147,aab998,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab030 = aab030;
  ODA_TRANSMIT_OBJECT.aab069 = aab069;
  ODA_TRANSMIT_OBJECT.aac147 = aac147;
  ODA_TRANSMIT_OBJECT.aab998 = aab998;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/jgbrenyuantb/GetListAction.do?method=getList',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

