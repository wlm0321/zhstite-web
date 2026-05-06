//ODA Generated JavaScript Stub for DepBatchQueryVS.java.depBatchQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="depBatchQueryStub.js"></script>
function depBatchQuery(sql,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.sql = sql;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/depbatchquery/DepBatchQueryAction.do?method=depBatchQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

