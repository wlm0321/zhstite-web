//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getSpecialMedicalBlackList
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSpecialMedicalBlackListStub.js"></script>
function getSpecialMedicalBlackList(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetSpecialMedicalBlackListAction.do?method=getSpecialMedicalBlackList',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

