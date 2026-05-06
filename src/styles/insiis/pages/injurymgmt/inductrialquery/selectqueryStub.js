//ODA Generated JavaScript Stub for InductrialQueryVS.java.selectquery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectqueryStub.js"></script>
function selectquery(filter,filter_1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.filter = filter;
  ODA_TRANSMIT_OBJECT.filter_1 = filter_1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/inductrialquery/SelectqueryAction.do?method=selectquery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

