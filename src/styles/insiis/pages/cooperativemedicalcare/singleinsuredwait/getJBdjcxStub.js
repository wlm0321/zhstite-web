//ODA Generated JavaScript Stub for NewPeople2VS.java.getJBdjcx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getJBdjcxStub.js"></script>
function getJBdjcx(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/singleinsuredwait/GetJBdjcxAction.do?method=getJBdjcx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

