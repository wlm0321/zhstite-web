//ODA Generated JavaScript Stub for FinancingVS.java.getFinancingList
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinancingListStub.js"></script>
function getFinancingList(aac147,aab301,aaf013,aaf030,bac150,bab107,sfcz,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac147 = aac147;
  ODA_TRANSMIT_OBJECT.aab301 = aab301;
  ODA_TRANSMIT_OBJECT.aaf013 = aaf013;
  ODA_TRANSMIT_OBJECT.aaf030 = aaf030;
  ODA_TRANSMIT_OBJECT.bac150 = bac150;
  ODA_TRANSMIT_OBJECT.bab107 = bab107;
  ODA_TRANSMIT_OBJECT.sfcz = sfcz;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landlessmgmt/financinglist/GetFinancingListAction.do?method=getFinancingList',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

