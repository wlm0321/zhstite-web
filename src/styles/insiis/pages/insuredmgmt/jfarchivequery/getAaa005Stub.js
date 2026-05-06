//ODA Generated JavaScript Stub for JFArchiveQueryVS.java.getAaa005
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaa005Stub.js"></script>
function getAaa005(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/jfarchivequery/GetAaa005Action.do?method=getAaa005',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

