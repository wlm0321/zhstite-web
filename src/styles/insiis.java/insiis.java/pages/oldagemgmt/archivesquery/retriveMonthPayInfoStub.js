//ODA Generated JavaScript Stub for ArchivesQueryVS.java.retriveMonthPayInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveMonthPayInfoStub.js"></script>
function retriveMonthPayInfo(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/archivesquery/RetriveMonthPayInfoAction.do?method=retriveMonthPayInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

