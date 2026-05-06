//ODA Generated JavaScript Stub for ArchiveQueryVS.java.tab8_2dbclick
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="tab8_2dbclickStub.js"></script>
function tab8_2dbclick(eaz047,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz047 = eaz047;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/Tab8_2dbclickAction.do?method=tab8_2dbclick',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

