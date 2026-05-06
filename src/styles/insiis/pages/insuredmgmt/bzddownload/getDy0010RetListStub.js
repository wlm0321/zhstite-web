//ODA Generated JavaScript Stub for DownloadCollectionVS.java.getDy0010RetList
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDy0010RetListStub.js"></script>
function getDy0010RetList(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/bzddownload/GetDy0010RetListAction.do?method=getDy0010RetList',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

