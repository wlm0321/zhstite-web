//ODA Generated JavaScript Stub for MonthCalcAuditVS.java.getauditinfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getauditinfoStub.js"></script>
function getauditinfo(amdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.amdto = amdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civiladmin/monthcalcaudit/GetauditinfoAction.do?method=getauditinfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

