//ODA Generated JavaScript Stub for CivilAdminAuditVS.java.getinfoforaudit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getinfoforauditStub.js"></script>
function getinfoforaudit(aac001,aae030,aae100,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  ODA_TRANSMIT_OBJECT.aae100 = aae100;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civiladmin/civiladminaudit/GetinfoforauditAction.do?method=getinfoforaudit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

