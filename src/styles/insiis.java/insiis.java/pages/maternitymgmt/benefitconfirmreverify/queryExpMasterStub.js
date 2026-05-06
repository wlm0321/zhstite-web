//ODA Generated JavaScript Stub for BenefitConfirmReverifyVS.java.queryExpMaster
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryExpMasterStub.js"></script>
function queryExpMaster(benDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.benDTO = benDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirmreverify/QueryExpMasterAction.do?method=queryExpMaster',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

