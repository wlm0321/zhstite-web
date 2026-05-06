//ODA Generated JavaScript Stub for ChxmonthlyverifyVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(aae002_str,aae002_end,akb020,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002_str = aae002_str;
  ODA_TRANSMIT_OBJECT.aae002_end = aae002_end;
  ODA_TRANSMIT_OBJECT.akb020 = akb020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/chxmonthlyverify/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

