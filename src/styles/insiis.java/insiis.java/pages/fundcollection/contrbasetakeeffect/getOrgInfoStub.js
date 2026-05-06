//ODA Generated JavaScript Stub for ContrBaseTakeEffectVS.java.getOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgInfoStub.js"></script>
function getOrgInfo(year,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.year = year;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbasetakeeffect/GetOrgInfoAction.do?method=getOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

