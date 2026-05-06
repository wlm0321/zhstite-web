//ODA Generated JavaScript Stub for CivilInfoAlterVS.java.getPersonCivilInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonCivilInfoStub.js"></script>
function getPersonCivilInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civiladmin/civilinfoalter/GetPersonCivilInfoAction.do?method=getPersonCivilInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

