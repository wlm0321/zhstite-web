//ODA Generated JavaScript Stub for ArchiveAlterVS.java.getAaa149ByAab022
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaa149ByAab022Stub.js"></script>
function getAaa149ByAab022(aab022,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab022 = aab022;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/GetAaa149ByAab022Action.do?method=getAaa149ByAab022',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

