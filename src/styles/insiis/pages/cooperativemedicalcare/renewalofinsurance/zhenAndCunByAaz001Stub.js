//ODA Generated JavaScript Stub for RenewalOfInsuranceVS.java.zhenAndCunByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="zhenAndCunByAaz001Stub.js"></script>
function zhenAndCunByAaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/renewalofinsurance/ZhenAndCunByAaz001Action.do?method=zhenAndCunByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

