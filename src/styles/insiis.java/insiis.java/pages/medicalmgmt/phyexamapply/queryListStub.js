//ODA Generated JavaScript Stub for PhyExamApplyVS.java.queryList
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryListStub.js"></script>
function queryList(peadto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.peadto = peadto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/phyexamapply/QueryListAction.do?method=queryList',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

