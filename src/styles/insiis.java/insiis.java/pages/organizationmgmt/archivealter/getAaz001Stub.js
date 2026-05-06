//ODA Generated JavaScript Stub for ArchiveAlterVS.java.getAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz001Stub.js"></script>
function getAaz001(eab001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/GetAaz001Action.do?method=getAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

