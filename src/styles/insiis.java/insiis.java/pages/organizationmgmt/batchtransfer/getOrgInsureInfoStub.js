//ODA Generated JavaScript Stub for BatchTransferVS.java.getOrgInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgInsureInfoStub.js"></script>
function getOrgInsureInfo(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/batchtransfer/GetOrgInsureInfoAction.do?method=getOrgInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

