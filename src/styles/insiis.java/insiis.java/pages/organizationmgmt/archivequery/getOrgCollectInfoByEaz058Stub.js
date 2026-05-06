//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getOrgCollectInfoByEaz058
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgCollectInfoByEaz058Stub.js"></script>
function getOrgCollectInfoByEaz058(eaz058,ead001,eaz035,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz058 = eaz058;
  ODA_TRANSMIT_OBJECT.ead001 = ead001;
  ODA_TRANSMIT_OBJECT.eaz035 = eaz035;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetOrgCollectInfoByEaz058Action.do?method=getOrgCollectInfoByEaz058',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

