//ODA Generated JavaScript Stub for ArchivesQueryVS.java.retriveMonthPayInfo1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveMonthPayInfo1Stub.js"></script>
function retriveMonthPayInfo1(aac001,bgAae002,edAae002,param1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.bgAae002 = bgAae002;
  ODA_TRANSMIT_OBJECT.edAae002 = edAae002;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/archivesquery/RetriveMonthPayInfo1Action.do?method=retriveMonthPayInfo1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

