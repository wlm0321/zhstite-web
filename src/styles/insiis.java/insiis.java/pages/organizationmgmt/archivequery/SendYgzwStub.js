//ODA Generated JavaScript Stub for ArchiveQueryVS.java.SendYgzw
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="SendYgzwStub.js"></script>
function SendYgzw(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/SendYgzwAction.do?method=SendYgzw',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

