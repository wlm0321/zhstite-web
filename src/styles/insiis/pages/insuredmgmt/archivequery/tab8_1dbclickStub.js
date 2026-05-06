//ODA Generated JavaScript Stub for ArchiveQueryVS.java.tab8_1dbclick
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="tab8_1dbclickStub.js"></script>
function tab8_1dbclick(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/Tab8_1dbclickAction.do?method=tab8_1dbclick',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

