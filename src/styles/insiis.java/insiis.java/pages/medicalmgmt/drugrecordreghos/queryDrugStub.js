//ODA Generated JavaScript Stub for DrugRecordRegVS.java.queryDrug
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryDrugStub.js"></script>
function queryDrug(nd,ake001,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.nd = nd;
  ODA_TRANSMIT_OBJECT.ake001 = ake001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/drugrecordreghos/QueryDrugAction.do?method=queryDrug',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

