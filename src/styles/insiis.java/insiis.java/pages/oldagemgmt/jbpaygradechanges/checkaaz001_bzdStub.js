//ODA Generated JavaScript Stub for JBpaygradechangesVS.java.checkaaz001_bzd
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkaaz001_bzdStub.js"></script>
function checkaaz001_bzd(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbpaygradechanges/Checkaaz001_bzdAction.do?method=checkaaz001_bzd',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

