//ODA Generated JavaScript Stub for DepBatchQueryVS.java.depBatchQuery1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="depBatchQuery1Stub.js"></script>
function depBatchQuery1(sql,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.sql = sql;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/depbatchquery/DepBatchQuery1Action.do?method=depBatchQuery1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

