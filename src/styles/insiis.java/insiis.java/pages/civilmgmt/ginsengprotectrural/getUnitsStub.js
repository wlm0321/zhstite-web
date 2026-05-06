//ODA Generated JavaScript Stub for GinsengProtectRuralVS.java.getUnits
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnitsStub.js"></script>
function getUnits(aaz001,eac066,aae035,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eac066 = eac066;
  ODA_TRANSMIT_OBJECT.aae035 = aae035;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ginsengprotectrural/GetUnitsAction.do?method=getUnits',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

