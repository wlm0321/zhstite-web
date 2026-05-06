//ODA Generated JavaScript Stub for PrintDeferredPaperVS.java.search
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchStub.js"></script>
function search(aaz001,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  //ODA_TRANSMIT_OBJECT.aae002_s = aae002_s;
  //ODA_TRANSMIT_OBJECT.aae002_e = aae002_e;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/printdeferredpaper/SearchAction.do?method=search',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

