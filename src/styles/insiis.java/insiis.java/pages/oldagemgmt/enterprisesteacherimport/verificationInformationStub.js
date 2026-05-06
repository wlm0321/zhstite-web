//ODA Generated JavaScript Stub for EnterprisesTeacherImportVS.java.verificationInformation
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="verificationInformationStub.js"></script>
function verificationInformation(lists,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.lists = lists;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterprisesteacherimport/VerificationInformationAction.do?method=verificationInformation',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

