//ODA Generated JavaScript Stub for ShiXiShengLaoRenGSVS.java.check
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkStub.js"></script>
function check(aac001,aaz001,eac066,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eac066 = eac066;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/shixishenglaorengs/CheckAction.do?method=check',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

