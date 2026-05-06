//ODA Generated JavaScript Stub for CardRegVS.java.getOrgInfoByaac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgInfoByaac001Stub.js"></script>
function getOrgInfoByaac001(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/cardreg/GetOrgInfoByaac001Action.do?method=getOrgInfoByaac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

