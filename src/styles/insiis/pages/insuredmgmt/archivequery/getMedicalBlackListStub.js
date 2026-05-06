//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getMedicalBlackList
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicalBlackListStub.js"></script>
function getMedicalBlackList(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetMedicalBlackListAction.do?method=getMedicalBlackList',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

