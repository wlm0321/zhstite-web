//ODA Generated JavaScript Stub for OldageTransinApplyVS.java.fundTransInDetail
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="fundTransInDetailStub.js"></script>
function fundTransInDetail(ead134,aaa121,ead164,aac003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead134 = ead134;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.ead164 = ead164;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransinapply/FundTransInDetailAction.do?method=fundTransInDetail',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

