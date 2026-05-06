//ODA Generated JavaScript Stub for InsureRegVS.java.findOrgInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOrgInsureInfoStub.js"></script>
function findOrgInsureInfo(aac001,aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/FindOrgInsureInfoAction.do?method=findOrgInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

